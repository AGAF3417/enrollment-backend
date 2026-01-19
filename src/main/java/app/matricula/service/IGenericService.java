package app.matricula.service;

import java.util.List;

public interface IGenericService<T, ID> {
    T save(T t) throws Exception;
    T update(ID id, T t) throws Exception;
    List<T> finAll() throws Exception;
    T findById(ID id) throws Exception;
    void delete(ID id) throws Exception;
}
