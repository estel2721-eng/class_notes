package array;

class Student {
	String name;

	void setName(String name) {
		this.name = name;
	}

	}

public static void main(String[] args) {
	Student s = new Student();
	s.setName("홍길동");

	System.out.println(s.name);

}
