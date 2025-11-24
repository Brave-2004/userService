package mapper;

public interface BasicMapper<T,V> {
    T toDto(V v);
    V toEntity(T t);
}
