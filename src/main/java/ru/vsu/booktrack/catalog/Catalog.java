package ru.vsu.booktrack.catalog;

import ru.vsu.booktrack.domain.AbstractEntity;

import java.util.List;
import java.util.Optional;

public interface Catalog<E extends AbstractEntity<ID>, ID> {
    void save(E entity);

    void delete(E entity);

    void deleteById(ID id);

    Optional<E> findById(ID id);

    List<E> findAll();

    boolean existsById(ID id);
}
