package example;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name ="institute")
public class Institute {
	
	@Id
	@GeneratedValue(strategy =GenerationType.SEQUENCE)
	private int id;
	
	@Column(name = "I_name" , nullable= false,length=100)
	private String name;
	@Column(name="avilable")
	private boolean status;
	
	public double getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Institute [id=" + id + ", name=" + name + ", status=" + status + "]";
	}
	public Institute(String name, boolean status) {

		this.name = name;
		this.status = status;
	}
	
	

}
