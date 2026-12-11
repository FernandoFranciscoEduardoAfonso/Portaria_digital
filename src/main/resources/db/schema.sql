-- Tabelas independentes (sem chaves estrangeiras)

CREATE TABLE IF NOT EXISTS departamento (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL,
    codigo TEXT UNIQUE NOT NULL,
    tem_curso INTEGER DEFAULT 0 -- 0 = Não, 1 = Sim (Booleano no SQLite)
);

CREATE TABLE IF NOT EXISTS curso (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL,
    codigo TEXT UNIQUE NOT NULL,
    id_departamento INTEGER NOT NULL,
    FOREIGN KEY (id_departamento) REFERENCES departamento(id)
);

CREATE TABLE IF NOT EXISTS usuario (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL,
    nif TEXT UNIQUE NOT NULL,
    perfil TEXT NOT NULL, -- aluno, professor, colaborador
    acesso TEXT NOT NULL, -- admin, seguranca, sem_acesso
    area_atuacao TEXT,
    data_criacao DATETIME DEFAULT CURRENT_TIMESTAMP,
    data_atualizacao DATETIME
);

-- Tabelas dependentes de usuario

CREATE TABLE IF NOT EXISTS login (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT UNIQUE NOT NULL,
    senha_hash TEXT NOT NULL,
    id_usuario INTEGER NOT NULL,
    ultimo_login DATETIME,
    logado INTEGER DEFAULT 0, -- 0 = Não, 1 = Sim (Booleano no SQLite)
    FOREIGN KEY (id_usuario) REFERENCES usuario(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS perfil_professor (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    id_usuario INTEGER UNIQUE NOT NULL,
    id_departamento INTEGER NOT NULL,
    cargo TEXT,
    FOREIGN KEY (id_usuario) REFERENCES usuario(id) ON DELETE CASCADE,
    FOREIGN KEY (id_departamento) REFERENCES departamento(id)
);

CREATE TABLE IF NOT EXISTS perfil_aluno (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    id_usuario INTEGER UNIQUE NOT NULL,
    id_curso INTEGER NOT NULL,
    ano_academico TEXT,
    turma TEXT,
    turno TEXT,
    sala TEXT,
    numero_processo TEXT UNIQUE NOT NULL, -- A chave lida no QR Code
    FOREIGN KEY (id_usuario) REFERENCES usuario(id) ON DELETE CASCADE,
    FOREIGN KEY (id_curso) REFERENCES curso(id)
);

-- Tabela de Logs (Inclui utilizadores e visitantes)

CREATE TABLE IF NOT EXISTS log (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    id_usuario INTEGER, -- Pode ser NULL se for um visitante
    nome_visitante TEXT,
    nif_visitante TEXT,
    data_entrada DATETIME NOT NULL,
    data_saida DATETIME, -- Fica NULL até a pessoa sair
    motivo_visita TEXT,
    tipo_saida TEXT,
    FOREIGN KEY (id_usuario) REFERENCES usuario(id)
);