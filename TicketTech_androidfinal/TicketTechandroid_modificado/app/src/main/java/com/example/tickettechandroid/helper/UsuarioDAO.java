package com.example.tickettechandroid.helper;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.tickettechandroid.model.Usuario;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class UsuarioDAO {

    private DatabaseHelper dbHelper;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    public UsuarioDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // Validar login
    public Usuario validarLogin(String email, String senha) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Usuario usuario = null;

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_USUARIOS,
                null,
                DatabaseHelper.COL_USUARIO_EMAIL + "=? AND " + DatabaseHelper.COL_USUARIO_SENHA + "=?",
                new String[]{email, senha},
                null, null, null
        );

        if (cursor.moveToFirst()) {
            usuario = cursorToUsuario(cursor);
        }

        cursor.close();
        db.close();
        return usuario;
    }

    // Cadastrar usuário
    public long cadastrarUsuario(Usuario usuario) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(DatabaseHelper.COL_USUARIO_NOME, usuario.getNome());
        values.put(DatabaseHelper.COL_USUARIO_EMAIL, usuario.getEmail());
        values.put(DatabaseHelper.COL_USUARIO_SENHA, usuario.getSenha());
        values.put(DatabaseHelper.COL_USUARIO_PERFIL, usuario.getPerfil());
        values.put(DatabaseHelper.COL_USUARIO_DATA_CADASTRO, dateFormat.format(new Date()));

        long id = db.insert(DatabaseHelper.TABLE_USUARIOS, null, values);
        db.close();
        return id;
    }

    // Atualizar usuário
    public int atualizarUsuario(Usuario usuario) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(DatabaseHelper.COL_USUARIO_NOME, usuario.getNome());
        values.put(DatabaseHelper.COL_USUARIO_EMAIL, usuario.getEmail());
        if (usuario.getSenha() != null && !usuario.getSenha().isEmpty()) {
            values.put(DatabaseHelper.COL_USUARIO_SENHA, usuario.getSenha());
        }
        values.put(DatabaseHelper.COL_USUARIO_PERFIL, usuario.getPerfil());

        int rows = db.update(DatabaseHelper.TABLE_USUARIOS, values,
                DatabaseHelper.COL_USUARIO_ID + "=?",
                new String[]{String.valueOf(usuario.getId())});
        db.close();
        return rows;
    }

    // Deletar usuário
    public int deletarUsuario(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int rows = db.delete(DatabaseHelper.TABLE_USUARIOS,
                DatabaseHelper.COL_USUARIO_ID + "=?",
                new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    // Buscar por ID
    public Usuario buscarPorId(int id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Usuario usuario = null;

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_USUARIOS,
                null,
                DatabaseHelper.COL_USUARIO_ID + "=?",
                new String[]{String.valueOf(id)},
                null, null, null
        );

        if (cursor.moveToFirst()) {
            usuario = cursorToUsuario(cursor);
        }

        cursor.close();
        db.close();
        return usuario;
    }

    // Verificar se email já existe
    public boolean emailExiste(String email) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_USUARIOS,
                new String[]{DatabaseHelper.COL_USUARIO_ID},
                DatabaseHelper.COL_USUARIO_EMAIL + "=?",
                new String[]{email},
                null, null, null
        );

        boolean existe = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return existe;
    }

    // Listar todos os usuários
    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_USUARIOS,
                null, null, null, null, null,
                DatabaseHelper.COL_USUARIO_NOME + " ASC"
        );

        while (cursor.moveToNext()) {
            lista.add(cursorToUsuario(cursor));
        }

        cursor.close();
        db.close();
        return lista;
    }

    // Buscar usuários por nome
    public List<Usuario> buscarPorNome(String nome) {
        List<Usuario> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_USUARIOS,
                null,
                DatabaseHelper.COL_USUARIO_NOME + " LIKE ?",
                new String[]{"%" + nome + "%"},
                null, null,
                DatabaseHelper.COL_USUARIO_NOME + " ASC"
        );

        while (cursor.moveToNext()) {
            lista.add(cursorToUsuario(cursor));
        }

        cursor.close();
        db.close();
        return lista;
    }

    // Converter cursor para Usuario
    private Usuario cursorToUsuario(Cursor cursor) {
        Usuario usuario = new Usuario();
        usuario.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_USUARIO_ID)));
        usuario.setNome(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_USUARIO_NOME)));
        usuario.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_USUARIO_EMAIL)));
        usuario.setSenha(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_USUARIO_SENHA)));
        usuario.setPerfil(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_USUARIO_PERFIL)));
        usuario.setDataCadastro(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_USUARIO_DATA_CADASTRO)));
        return usuario;
    }
}