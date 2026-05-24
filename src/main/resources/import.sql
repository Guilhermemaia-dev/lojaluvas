-- This file allow to write SQL commands that will be emitted in test and dev.
-- The commands are commented as their support depends on the database.
-- For this project, quarkus is configured for PostgreSQL and ddl is drop-and-create.

-- marcas
insert into marca (id, nome) values (1, 'Adidas');
insert into marca (id, nome) values (2, 'Vollo');
insert into marca (id, nome) values (3, 'Nike');
insert into marca (id, nome) values (4, 'Pretorian');
insert into marca (id, nome) values (5, 'Maximum');
insert into marca (id, nome) values (6, 'New');

-- materiais
insert into material (id, nome) values (1, 'Couro');
insert into material (id, nome) values (2, 'Sintético');
insert into material (id, nome) values (3, 'Veludo');

-- fornecedores
insert into fornecedor (id, nome, telefone) values (1, 'Fornecedor A', '123456789');
insert into fornecedor (id, nome, telefone) values (2, 'Fornecedor B', '987654321');

-- itens
insert into item (id, nome, descricao) values (1, 'Luva MMA 14OZ', 'Luva para MMA');
insert into item (id, nome, descricao) values (2, 'Luva Boxe 16OZ', 'Luva para Boxe');
insert into item (id, nome, descricao) values (3, 'Luva MMA 12OZ', 'Luva para MMA');
insert into item (id, nome, descricao) values (4, 'Luva Kickboxing 12OZ', 'Luva para Kickboxing');
insert into item (id, nome, descricao) values (5, 'Luva Muay Thai 16OZ', 'Luva para Muay Thai');
insert into item (id, nome, descricao) values (6, 'Luva Taekwondo 12OZ', 'Luva para Taekwondo');

-- luvas
insert into luva (id, marca_id, material_id, modalidade, tamanho, tipo, corLuva) values (1, 1, 1, 'MMA', '14OZ', 'Competição', 'AZUL');
insert into luva (id, marca_id, material_id, modalidade, tamanho, tipo, corLuva) values (2, 2, 1, 'BOXE', '16OZ', 'Treino', 'VERMELHO');
insert into luva (id, marca_id, material_id, modalidade, tamanho, tipo, corLuva) values (3, 3, 2, 'MMA', '12OZ', 'Competição', 'PRETO');
insert into luva (id, marca_id, material_id, modalidade, tamanho, tipo, corLuva) values (4, 4, 2, 'KICKBOXING', '12OZ', 'Treino', 'BRANCO');
insert into luva (id, marca_id, material_id, modalidade, tamanho, tipo, corLuva) values (5, 5, 3, 'MUAYTHAI', '16OZ', 'Competição', 'PRETO');
insert into luva (id, marca_id, material_id, modalidade, tamanho, tipo, corLuva) values (6, 6, 3, 'TAEKWONDO', '12OZ', 'Treino', 'VERMELHO');

-- estoques (um para cada produto)
insert into estoque (id, quantidade_atual, produto_id) values (1, 100, 1);
insert into estoque (id, quantidade_atual, produto_id) values (2, 50, 2);
insert into estoque (id, quantidade_atual, produto_id) values (3, 75, 3);
insert into estoque (id, quantidade_atual, produto_id) values (4, 30, 4);
insert into estoque (id, quantidade_atual, produto_id) values (5, 60, 5);
insert into estoque (id, quantidade_atual, produto_id) values (6, 40, 6);

-- lotes
insert into lote (id, data_entrada, quantidade_inicial, produto_id, fornecedor_id) values (1, '2023-01-01', 50, 1, 1);
insert into lote (id, data_entrada, quantidade_inicial, produto_id, fornecedor_id) values (2, '2023-02-01', 25, 2, 2);
insert into lote (id, data_entrada, quantidade_inicial, produto_id, fornecedor_id) values (3, '2023-03-01', 75, 3, 1);

-- movimentacoes (exemplos)
insert into movimentacao (id, quantidade, tipo, estoque_id) values (1, 10, 'ENTRADA', 1);
insert into movimentacao (id, quantidade, tipo, estoque_id) values (2, 5, 'SAIDA', 1);
insert into movimentacao (id, quantidade, tipo, estoque_id) values (3, 80, 'AJUSTE', 2);
