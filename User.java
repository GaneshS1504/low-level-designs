package movieticketbooking;

import java.util.Objects;

public class User {

	private int userId;
	private String name;
	private String emailAdress;
	public User(int userId, String name, String emailAdress) {
		super();
		this.userId = userId;
		this.name = name;
		this.emailAdress = emailAdress;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmailAdress() {
		return emailAdress;
	}
	public void setEmailAdress(String emailAdress) {
		this.emailAdress = emailAdress;
	}
	@Override
	public int hashCode() {
		return Objects.hash(emailAdress, name, userId);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		User other = (User) obj;
		return Objects.equals(emailAdress, other.emailAdress) && Objects.equals(name, other.name)
				&& userId == other.userId;
	}
	
	
}
