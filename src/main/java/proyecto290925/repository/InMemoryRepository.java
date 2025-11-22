package proyecto290925.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryRepository<T> {

    private final Map<Long, T> data = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    /**
     * Devuelve todos los elementos almacenados.
     */
    public List<T> findAll() {
        return new ArrayList<>(data.values());
    }

    /**
     * Busca un elemento por su ID.
     */
    public Optional<T> findById(Long id) {
        return Optional.ofNullable(data.get(id));
    }

    /**
     * Guarda un nuevo elemento (crea ID automáticamente si no existe).
     */
    public T saveNew(T entity) {
        Long id = sequence.incrementAndGet();
        data.put(id, entity);
        return entity;
    }

    /**
     * Guarda o actualiza un elemento con un ID específico.
     */
    public T save(Long id, T entity) {
        data.put(id, entity);
        return entity;
    }

    /**
     * Elimina un elemento por ID.
     */
    public void delete(Long id) {
        data.remove(id);
    }

    /**
     * Genera el siguiente ID disponible.
     */
    public long nextId() {
        return sequence.incrementAndGet();
    }
}