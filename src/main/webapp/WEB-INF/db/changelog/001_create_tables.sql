
    create sequence  Atendimento_SEQ start with 1 increment by 1;

    create sequence  Bairro_SEQ start with 1 increment by 1;

    create sequence  Cidade_SEQ start with 1 increment by 1;

    create sequence  Cliente_SEQ start with 1 increment by 1;

    create sequence  Contato_SEQ start with 1 increment by 1;

    create sequence  Dvr_SEQ start with 1 increment by 1;

    create sequence  FechamentoOs_SEQ start with 1 increment by 1;

    create sequence  Modelo_SEQ start with 1 increment by 1;

    create sequence  MotivoOs_SEQ start with 1 increment by 1;

    create sequence  OrdemServico_SEQ start with 1 increment by 1;

    create sequence  Porta_SEQ start with 1 increment by 1;

    create sequence  StatusPortas_SEQ start with 1 increment by 1;

    create sequence  Usuario_SEQ start with 1 increment by 1;

    create sequence  VerificacaoGravacao_SEQ start with 1 increment by 1;

    create table  Atendimento (;
        cliene integer not null,
        dvr integer,
        id integer not null,
        dataAtendimento timestamp(6) not null,
        descricao varchar(255),
        primary key (id)
    )

    create table  Bairro (;
        cidade integer not null,
        id integer not null,
        nome varchar(255) not null unique,
        primary key (id)
    )

    create table  Cidade (;
        id integer not null,
        nome varchar(255) not null,
        primary key (id)
    )

    create table  Cliente (;
        bairro integer not null unique,
        codigoService integer,
        id integer not null,
        numero integer not null,
        complemento varchar(255),
        dominio varchar(255) not null,
        fantazia varchar(255) not null,
        razaoSocial varchar(255) not null,
        referencia varchar(255),
        rua varchar(255) not null,
        telefone1 varchar(255) not null,
        telefone2 varchar(255),
        primary key (id)
    )

    create table  Contato (;
        cliente integer unique,
        id integer not null,
        email varchar(255),
        nome varchar(255),
        telefone varchar(255),
        primary key (id)
    )

    create table  Dvr (;
        cliente integer not null unique,
        id integer not null,
        portaHttp integer not null,
        portaServico integer not null,
        dnsAlternativo varchar(255),
        dnsPrincipal varchar(255) not null,
        fabricante varchar(255) not null,
        gateway varchar(255) not null,
        ip varchar(255) not null,
        mascara varchar(255) not null,
        modeloFabricante varchar(255) not null,
        numeroSerie varchar(255) unique,
        primary key (id)
    )

    create table  FechamentoOs (;
        id integer not null,
        os integer not null unique,
        dataFechamento timestamp(6) not null,
        dataVisita timestamp(6) not null,
        motivoFechamento varchar(255) not null,
        observcaoServico varchar(255),
        tecnico varchar(255) not null,
        primary key (id)
    )

    create table  Modelo (;
        id integer not null,
        descricaoModelo varchar(255) not null,
        fabricante varchar(255) not null,
        primary key (id)
    )

    create table  MotivoOs (;
        id integer not null,
        descricao varchar(255) not null unique,
        primary key (id)
    )

    create table  OrdemServico (;
        cliente integer not null unique,
        codigoService integer,
        dvr integer unique,
        fechamento integer unique,
        id integer not null,
        motivoOs integer not null unique,
        dataAbertura timestamp(6) not null,
        prioridadeOs varchar(11) not null,
        descricao varchar(255) not null,
        solicitante varchar(255),
        primary key (id)
    )

    create table  OrdemServico_Contato (;
        OrdemServico_id integer not null,
        contatos_id integer not null unique
    )

    create table  Porta (;
        id integer not null,
        numero integer not null,
        descricao varchar(255) not null,
        primary key (id)
    )

    create table  StatusPortas (;
        dvr integer,
        id integer not null,
        portaHttp boolean not null,
        portaServico boolean not null,
        dataTeste timestamp(6) not null,
        primary key (id)
    )

    create table  Usuario (;
        id integer not null,
        nome varchar(255),
        nomeUsuario varchar(255),
        privilegio varchar(255),
        senha varchar(255),
        primary key (id)
    )

    create table  VerificacaoGravacao (;
        dvr integer unique,
        id integer not null,
        qtdGravacao integer not null,
        dataTeste timestamp(6) not null,
        hd varchar(255),
        status varchar(255),
        usuario varchar(255),
        primary key (id)
    )

alter table if exists Atendimento ;
add constraint FKk5scdmo06h70bgba8vg94s1ji  foreign key (cliene)  references Cliente;

alter table if exists Atendimento ;
add constraint FKqj56cn9736il3j5w42k1oji8i  foreign key (dvr)  references Dvr;

alter table if exists Bairro ;
add constraint FK60r3aysiw339apo88005c6d16  foreign key (cidade)  references Cidade;

alter table if exists Cliente ;
add constraint FKsx0wookphpc7fqnnqa3k2407x  foreign key (bairro)  references Bairro;

alter table if exists Contato ;
add constraint FKrxa4tp9hc7ui00plaqc5vf9du  foreign key (cliente)  references Cliente;

alter table if exists Dvr ;
add constraint FK5f1tpy926i5o77scylflk0d3h  foreign key (cliente)  references Cliente;

alter table if exists FechamentoOs ;
add constraint FKr6r0loqbo1dmfksppmf61qk7v  foreign key (os)  references OrdemServico;

alter table if exists OrdemServico ;
add constraint FKtevyt4l4fmx6tqe7mwo66tpdq  foreign key (cliente)  references Cliente;

alter table if exists OrdemServico ;
add constraint FKnb4hlxe2gs3ua9yglj16m75mm  foreign key (dvr)  references Dvr;

alter table if exists OrdemServico ;
add constraint FKe792ew2ov80r13ge17en5ws2q  foreign key (fechamento)  references FechamentoOs;

alter table if exists OrdemServico ;
add constraint FKq72dw6n4g5tr6q6at7ko9oocg  foreign key (motivoOs)  references MotivoOs;

alter table if exists OrdemServico_Contato ;
add constraint FK5u0rg5lwshnhjw4s47mm8ovr2  foreign key (contatos_id)  references Contato;

alter table if exists OrdemServico_Contato ;
add constraint FKog5elmqdtdcs6b2eaiajrdtqb  foreign key (OrdemServico_id)  references OrdemServico;

alter table if exists StatusPortas ;
add constraint FKqysl7pxmp349hcikuqc60r80f  foreign key (dvr)  references Dvr;

alter table if exists VerificacaoGravacao ;
add constraint FKn250fy4bwgh6uu2ibr544sd3  foreign key (dvr)  references Dvr;