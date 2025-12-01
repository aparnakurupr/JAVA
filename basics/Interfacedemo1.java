package basics;
interface Animalnew {
	    void sound();
	}
class Dognew implements Animal {
	    public void sound() {
	        System.out.println("Woof");
	    }
	}
	class Cat implements Animal {
	    public void sound() {
	        System.out.println("Woof");
	    }
	}

	public class Interfacedemo1 {
	    public static void main(String[] args) {
	        Animal dog = new Dog();
	        Animal cat = new Cat();
	        dog.sound();
	        cat.sound();
	    }
	}

