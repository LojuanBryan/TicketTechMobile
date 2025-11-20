package com.example.tickettechandroid.helper;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.tickettechandroid.model.Usuario;

public class SessaoHelper {

    private static final String PREF_NAME = "BibliotecaVirtualPrefs";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USER_ID = "userId";
    private static final String KEY_USER_NOME = "userNome";
    private static final String KEY_USER_EMAIL = "userEmail";
    private static final String KEY_USER_PERFIL = "userPerfil";

    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;
    private Context context;

    public SessaoHelper(Context context) {
        this.context = context;
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    // Criar sessão de login
    public void criarSessaoLogin(Usuario usuario) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putInt(KEY_USER_ID, usuario.getId());
        editor.putString(KEY_USER_NOME, usuario.getNome());
        editor.putString(KEY_USER_EMAIL, usuario.getEmail());
        editor.putString(KEY_USER_PERFIL, usuario.getPerfil());
        editor.commit();
    }

    // Verificar se está logado
    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    // Obter usuário da sessão
    public Usuario getUsuarioSessao() {
        if (!isLoggedIn()) {
            return null;
        }

        Usuario usuario = new Usuario();
        usuario.setId(prefs.getInt(KEY_USER_ID, -1));
        usuario.setNome(prefs.getString(KEY_USER_NOME, ""));
        usuario.setEmail(prefs.getString(KEY_USER_EMAIL, ""));
        usuario.setPerfil(prefs.getString(KEY_USER_PERFIL, ""));

        return usuario;
    }

    // Logout - remover sessão
    public void removerSessao() {
        editor.clear();
        editor.commit();
    }

    // Verificar se é admin
    public boolean isAdmin() {
        if (!isLoggedIn()) {
            return false;
        }
        return "Admin".equals(prefs.getString(KEY_USER_PERFIL, ""));
    }

    // Obter ID do usuário logado
    public int getUsuarioId() {
        return prefs.getInt(KEY_USER_ID, -1);
    }

    // Obter nome do usuário logado
    public String getUsuarioNome() {
        return prefs.getString(KEY_USER_NOME, "");
    }
}