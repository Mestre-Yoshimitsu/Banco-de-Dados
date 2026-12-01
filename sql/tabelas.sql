create table if not exists carro (
  id_carro serial primary key,
  placa varchar(10),
  marca varchar(20),
  modelo varchar(20),
  valor_diaria numeric(8,2),
  quilometragem int,
  disponivel boolean default true
);
create table if not exists cliente (
  id_cliente serial primary key,
  nome varchar(40),
  telefone varchar(30),
  endereco varchar(40),
  saldo numeric(8,2)
);
create table if not exists aluguel (
  id_aluguel serial primary key,
  quantidade_de_dias int,
  valor_total numeric(8,2),
  status_aluguel boolean default true,
  quilometros_percorridos int,
  id_cliente int,
  id_carro int,
  Foreign key (id_cliente) references cliente(id_cliente),
  Foreign key (id_carro) references carro(id_carro)
);

