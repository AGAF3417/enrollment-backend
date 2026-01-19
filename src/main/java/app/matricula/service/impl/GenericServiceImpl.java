package app.matricula.service.impl;

import app.matricula.exception.ModelNotFoundException;
import app.matricula.repository.IGenericRepository;
import app.matricula.service.IGenericService;
import org.springframework.javapoet.ClassName;

import java.lang.reflect.Method;
import java.util.List;

public abstract class GenericServiceImpl<T, ID> implements IGenericService<T, ID> {

    protected abstract IGenericRepository<T, ID> getRepository();

    @Override
    public T save(T t) throws Exception {
        return getRepository().save(t);
    }

    @Override
    public T update(ID id, T t) throws Exception {
        //VALIDAR ID
        String className = t.getClass().getSimpleName();
        String methodName = "set" + className + "Id";
        Method setIdMethod = t.getClass().getMethod(methodName,id.getClass());
        setIdMethod.invoke(t,id);

        getRepository().findById(id).orElseThrow(() -> new ModelNotFoundException("ID NOT FOUND: " + id));
        return getRepository().save(t);
    }

    @Override
    public List<T> finAll() throws Exception {
        return getRepository().findAll();
    }

    @Override
    public T findById(ID id) throws Exception {
        return getRepository().findById(id).orElseThrow(() -> new ModelNotFoundException("ID NOT FOUND: " + id));
    }

    @Override
    public void delete(ID id) throws Exception {
        getRepository().findById(id).orElseThrow(() -> new ModelNotFoundException("ID NOT FOUND: " + id));
        getRepository().deleteById(id);
    }
}
