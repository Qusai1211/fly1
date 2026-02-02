package fly;

abstract public class Person {
private String id;
private String name;



public String getId() {
	return id;
}



public void setId(String id) {
	if(!id.isEmpty()) {
		System.out.println(" ID "+id);
	}else { System.out.println(" write ID please "+id);
	this.id = id;
	}
}



public String getName() {
	return name;
}



public void setName(String name) {
	if(!name.isEmpty() && name.length()>=50) {
		
	}
	this.name = name;
}



abstract public void displayInfo();


}
