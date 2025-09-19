package android.marianainacio.etimpamiimarianainaciologinmvc.controller;

import android.marianainacio.etimpamiimarianainaciologinmvc.model.Usuario;

import java.util.List;

interface iCrud <T> {
    public boolean incluir(T obj);
    public boolean alterar(T obj);
    public boolean deletar(T obj);
    public List<T> listar();


}
