FROM maven:3.10-amazoncorretto-17-debian as build

ARG DATABASE_URL
ARG DATABASE_USER
ARG DATABASE_PASSWORD
ARG DATABASE_DRIVER

ENV DATABASE_URL=$DATABASE_URL
ENV DATABASE_USER=$DATABASE_USER
ENV DATABASE_PASSWORD=$DATABASE_PASSWORD
ENV DATABASE_DRIVER=$DATABASE_DRIVER


WORKDIR /usr/app
COPY pom.xml .
RUN mvn dependency:resolve
RUN mvn dependency:resolve-plugins
COPY ./src ./src

RUN echo \
     "<Context>\
	  <Resource name=\"sistema\" type=\"javax.sql.DataSource\"\
	     maxActive=\"100\" maxIdle=\"30\" maxWait=\"3200\"\
	     url=\"$DATABASE_URL\"\
	     driverClassName=\"$DATABASE_DRIVER\"\
	     username=\"$DATABASE_USER\" password=\"$DATABASE_PASSWORD\" />\
		<Realm className=\"org.apache.catalina.realm.DataSourceRealm\"\
			userTable=\"Usuario\"\
			userNameCol=\"nomeUsuario\"\
			userCredCol=\"senha\"\
			userRoleTable=\"Usuario\"\
			roleNameCol=\"privilegio\"\
			localDataSource=\"true\"\
			dataSourceName=\"sistema\" />\
	</Context>" > ./src/main/webapp/META-INF/context.xml

RUN mvn install 


FROM tomcat:11.0.4-jre17-temurin-noble

COPY --from=build /root/.m2/repository/mysql/mysql-connector-java/8.0.22/mysql-connector-java-8.0.22.jar   $CATALINA_HOME/lib/
COPY --from=build /root/.m2/repository/org/postgresql/postgresql/42.7.15/postgresql-42.7.15.jar  $CATALINA_HOME/lib/
COPY --from=build /usr/app/target/sistema.war   $CATALINA_HOME/webapps/sistema.war
