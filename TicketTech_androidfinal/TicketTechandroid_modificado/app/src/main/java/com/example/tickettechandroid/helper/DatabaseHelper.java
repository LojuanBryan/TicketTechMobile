package com.example.tickettechandroid.helper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "TicketTechDB";
    private static final int DATABASE_VERSION = 3;

    // Tabela Usuarios
    public static final String TABLE_USUARIOS = "Usuarios";
    public static final String COL_USUARIO_ID = "Id";
    public static final String COL_USUARIO_NOME = "Nome";
    public static final String COL_USUARIO_EMAIL = "Email";
    public static final String COL_USUARIO_SENHA = "Senha";
    public static final String COL_USUARIO_PERFIL = "Perfil";
    public static final String COL_USUARIO_DATA_CADASTRO = "DataCadastro";

    // Tabela Chamados
    public static final String TABLE_CHAMADOS = "Chamados";
    public static final String COL_CHAMADO_ID = "Id";
    public static final String COL_CHAMADO_TITULO = "Titulo";
    public static final String COL_CHAMADO_DESCRICAO = "Descricao";
    public static final String COL_CHAMADO_USUARIO_ID = "UsuarioId";
    public static final String COL_CHAMADO_STATUS = "Status";
    public static final String COL_CHAMADO_PRIORIDADE = "Prioridade";
    public static final String COL_CHAMADO_DATA_CRIACAO = "DataCriacao";
    public static final String COL_CHAMADO_DATA_RESOLUCAO = "DataResolucao";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Criar tabela Usuarios
        String createUsuarios = "CREATE TABLE " + TABLE_USUARIOS + " (" +
                COL_USUARIO_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USUARIO_NOME + " TEXT NOT NULL, " +
                COL_USUARIO_EMAIL + " TEXT NOT NULL UNIQUE, " +
                COL_USUARIO_SENHA + " TEXT NOT NULL, " +
                COL_USUARIO_PERFIL + " TEXT NOT NULL, " +
                COL_USUARIO_DATA_CADASTRO + " TEXT NOT NULL)";
        db.execSQL(createUsuarios);

        // Criar tabela Chamados
        String createChamados = "CREATE TABLE " + TABLE_CHAMADOS + " (" +
                COL_CHAMADO_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_CHAMADO_TITULO + " TEXT NOT NULL, " +
                COL_CHAMADO_DESCRICAO + " TEXT NOT NULL, " +
                COL_CHAMADO_USUARIO_ID + " INTEGER NOT NULL, " +
                COL_CHAMADO_STATUS + " TEXT NOT NULL, " +
                COL_CHAMADO_PRIORIDADE + " TEXT NOT NULL, " +
                COL_CHAMADO_DATA_CRIACAO + " TEXT NOT NULL, " +
                COL_CHAMADO_DATA_RESOLUCAO + " TEXT, " +
                "FOREIGN KEY(" + COL_CHAMADO_USUARIO_ID + ") REFERENCES " + TABLE_USUARIOS + "(" + COL_USUARIO_ID + "))";
        db.execSQL(createChamados);

        // Inserir usuário admin padrão
        String insertAdmin = "INSERT INTO " + TABLE_USUARIOS +
                " (" + COL_USUARIO_NOME + ", " + COL_USUARIO_EMAIL + ", " +
                COL_USUARIO_SENHA + ", " + COL_USUARIO_PERFIL + ", " + COL_USUARIO_DATA_CADASTRO + ")" +
                " VALUES ('Administrador', 'admin@tickettech.com', 'admin123', 'Admin', datetime('now'))";
        db.execSQL(insertAdmin);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CHAMADOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USUARIOS);
        onCreate(db);
    }
}
