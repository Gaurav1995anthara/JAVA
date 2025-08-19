package oopsConcepts;

public interface Flyer extends Animal{
	
	default void sleep() {
		System.out.println("sleep - Flyer");
	}

}
