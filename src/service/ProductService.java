package service;

import adapter.DatabaseStorage;
import adapter.PersistInterface;
import domain.EntityInterface;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.UUID;

public class ProductService implements ServiceInterface{
    PersistInterface armanezamento = new DatabaseStorage();


    @Override
    public void create(EntityInterface entity) {
        this.armanezamento.save(entity);
    }

    @Override
    public void delete(EntityInterface entity) {
        this.armanezamento.delete(entity);
    }

    @Override
    public void listAll() {
        ArrayList<EntityInterface> dados = armanezamento.listAll();
        for (int i = 0; i < dados.size(); i++) {
            IO.println(dados.get(i));
        }
    }

    @Override
    public EntityInterface getById(UUID id) {
        return armanezamento.findOneById(id);
    }

    public UUID generateUUID() {
        return UUID.randomUUID();
    }
}
