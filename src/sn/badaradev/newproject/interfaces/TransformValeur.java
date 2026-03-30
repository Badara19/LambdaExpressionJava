package sn.badaradev.newproject.interfaces;
@FunctionalInterface

public interface TransformValeur<T,R> {
	String transformer(T object ,R object2);
}
