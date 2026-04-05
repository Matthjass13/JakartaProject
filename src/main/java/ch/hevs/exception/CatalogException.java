package ch.hevs.exception;

public class CatalogException extends RuntimeException {

	public CatalogException() {
		super();
	}

	public CatalogException(String arg0) {
		super(arg0);
	}

	public CatalogException(String arg0, Throwable arg1) {
		super(arg0, arg1);
	}

	public CatalogException(Throwable arg0) {
		super(arg0);
	}

}