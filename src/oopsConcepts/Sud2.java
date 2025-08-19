package oopsConcepts;

public interface Sud2 {

	public void add();
	
	public void sub();
	
	default void mul() {
		System.out.println("mul - sud2");
	}
	
	 static void div() {
		System.out.println("sud2 - -divvv");
	}
	
	private void dam() {
		
		System.out.println("dammm");
	}
}
