package oopsConcepts;

public interface Animal {

	default void sleep() {
		System.out.println("sleep - animal");
	}
}
