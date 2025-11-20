package com.example.tickettechandroid.helper;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.tickettechandroid.model.Chamado;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ChamadoDAO {

    private DatabaseHelper dbHelper;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    public ChamadoDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // Inserir chamado
    public long inserir(Chamado chamado) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(DatabaseHelper.COL_CHAMADO_TITULO, chamado.getTitulo());
        values.put(DatabaseHelper.COL_CHAMADO_DESCRICAO, chamado.getDescricao());
        values.put(DatabaseHelper.COL_CHAMADO_USUARIO_ID, chamado.getUsuarioId());
        values.put(DatabaseHelper.COL_CHAMADO_STATUS, chamado.getStatus());
        values.put(DatabaseHelper.COL_CHAMADO_PRIORIDADE, chamado.getPrioridade());
        values.put(DatabaseHelper.COL_CHAMADO_DATA_CRIACAO, dateFormat.format(new Date()));

        long id = db.insert(DatabaseHelper.TABLE_CHAMADOS, null, values);
        db.close();
        return id;
    }

    // Atualizar status para resolvido
    public boolean resolverChamado(int chamadoId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(DatabaseHelper.COL_CHAMADO_STATUS, "Resolvido");
        values.put(DatabaseHelper.COL_CHAMADO_DATA_RESOLUCAO, dateFormat.format(new Date()));

        int rows = db.update(DatabaseHelper.TABLE_CHAMADOS, values,
                DatabaseHelper.COL_CHAMADO_ID + "=?",
                new String[]{String.valueOf(chamadoId)});
        db.close();
        return rows > 0;
    }

    // Listar chamados por status
    public List<Chamado> listarPorStatus(String status) {
        List<Chamado> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String query = "SELECT c.*, u." + DatabaseHelper.COL_USUARIO_NOME +
                " FROM " + DatabaseHelper.TABLE_CHAMADOS + " c" +
                " INNER JOIN " + DatabaseHelper.TABLE_USUARIOS + " u ON c." +
                DatabaseHelper.COL_CHAMADO_USUARIO_ID + " = u." + DatabaseHelper.COL_USUARIO_ID +
                " WHERE c." + DatabaseHelper.COL_CHAMADO_STATUS + " = ?" +
                " ORDER BY c." + DatabaseHelper.COL_CHAMADO_DATA_CRIACAO + " DESC";

        Cursor cursor = db.rawQuery(query, new String[]{status});

        while (cursor.moveToNext()) {
            lista.add(cursorToChamado(cursor));
        }

        cursor.close();
        db.close();
        return lista;
    }

    // Listar chamados de um usuário
    public List<Chamado> listarPorUsuario(int usuarioId) {
        List<Chamado> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String query = "SELECT c.*, u." + DatabaseHelper.COL_USUARIO_NOME +
                " FROM " + DatabaseHelper.TABLE_CHAMADOS + " c" +
                " INNER JOIN " + DatabaseHelper.TABLE_USUARIOS + " u ON c." +
                DatabaseHelper.COL_CHAMADO_USUARIO_ID + " = u." + DatabaseHelper.COL_USUARIO_ID +
                " WHERE c." + DatabaseHelper.COL_CHAMADO_USUARIO_ID + " = ?" +
                " ORDER BY c." + DatabaseHelper.COL_CHAMADO_DATA_CRIACAO + " DESC";

        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(usuarioId)});

        while (cursor.moveToNext()) {
            lista.add(cursorToChamado(cursor));
        }

        cursor.close();
        db.close();
        return lista;
    }

    // Buscar por ID
    public Chamado buscarPorId(int id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Chamado chamado = null;

        String query = "SELECT c.*, u." + DatabaseHelper.COL_USUARIO_NOME +
                " FROM " + DatabaseHelper.TABLE_CHAMADOS + " c" +
                " INNER JOIN " + DatabaseHelper.TABLE_USUARIOS + " u ON c." +
                DatabaseHelper.COL_CHAMADO_USUARIO_ID + " = u." + DatabaseHelper.COL_USUARIO_ID +
                " WHERE c." + DatabaseHelper.COL_CHAMADO_ID + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(id)});

        if (cursor.moveToFirst()) {
            chamado = cursorToChamado(cursor);
        }

        cursor.close();
        db.close();
        return chamado;
    }

    // Deletar chamado
    public int deletar(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int rows = db.delete(DatabaseHelper.TABLE_CHAMADOS,
                DatabaseHelper.COL_CHAMADO_ID + "=?",
                new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    // Converter cursor para Chamado
    private Chamado cursorToChamado(Cursor cursor) {
        Chamado chamado = new Chamado();
        chamado.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_CHAMADO_ID)));
        chamado.setTitulo(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_CHAMADO_TITULO)));
        chamado.setDescricao(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_CHAMADO_DESCRICAO)));
        chamado.setUsuarioId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_CHAMADO_USUARIO_ID)));
        chamado.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_CHAMADO_STATUS)));
        chamado.setPrioridade(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_CHAMADO_PRIORIDADE)));
        chamado.setDataCriacao(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_CHAMADO_DATA_CRIACAO)));

        int resolucaoIndex = cursor.getColumnIndexOrThrow(DatabaseHelper.COL_CHAMADO_DATA_RESOLUCAO);
        if (!cursor.isNull(resolucaoIndex)) {
            chamado.setDataResolucao(cursor.getString(resolucaoIndex));
        }

        chamado.setNomeUsuario(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_USUARIO_NOME)));

        return chamado;
    }
}