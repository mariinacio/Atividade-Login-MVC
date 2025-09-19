package android.marianainacio.etimpamiimarianainaciologinmvc.controller;
import android.content.ContentValues;
import android.content.Context;

import android.marianainacio.etimpamiimarianainaciologinmvc.datamodel.UsuarioDataModel;
import android.marianainacio.etimpamiimarianainaciologinmvc.datasource.AppDataBase;
import android.marianainacio.etimpamiimarianainaciologinmvc.model.Usuario;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class UsuarioController extends AppDataBase implements iCrud<Usuario> {

    ContentValues dadosDoObjeto;
    public UsuarioController(Context context) {
        super(context);
    }

    @Override
    public boolean incluir(Usuario obj) {
        dadosDoObjeto = new ContentValues() ;
        dadosDoObjeto.put(UsuarioDataModel.NOME, obj.getNome() );
        dadosDoObjeto.put(UsuarioDataModel.EMAIL, obj.getEmail());
        dadosDoObjeto.put(UsuarioDataModel.SENHA, obj.getSenha());

        return insert(UsuarioDataModel.TABELA, dadosDoObjeto);
    }

    @Override
    public boolean alterar(Usuario obj) {
        return false;
    }

    @Override
    public boolean deletar(Usuario obj) {
        return false;
    }

    @Override
    public List<Usuario> listar() {
        return Collections.emptyList();
    }

    public boolean checaSenha(String username, String password) {
        return checkUserPassword(username, password);
    }

    public boolean checaUsuario(String user) {
        return checkUser(user);
    }
}