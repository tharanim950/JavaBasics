package basic;

public class Circle {
	double radius;
	double pi;
	
	Circle (){
		radius = 1.0;
		pi = 3.14;
		
	}
	
	Circle(double radius, double pi){
		this.radius = radius;
		this.pi = pi;
		
	}
	
	double calculateCircumference() {
		return 2* pi * radius;
		
	}

	public static void main (String[] args) {
		Circle c1 = new Circle();
		System.out.println("default circumference : " + c1.calculateCircumference());
		
		Circle c2 = new Circle(3, 3.14);
		System.out.println("custom circumference : " + c2.calculateCircumference());
	}
}
