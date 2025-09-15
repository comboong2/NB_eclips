package p1;

public class Owner {
	private String name;
	private String address;
	private String phone;
	public String Owner = name + " " + address + " " + phone;

	public String getName() 
	{
		return name;
	}

	public String getAddress() 
	{
		return address;
	}

	public void setAddress(String address) 
	{
		this.address = address;
	}

	public String getPhone() 
	{
		return phone;
	}

	public void setPhone(String phone) 
	{
		this.phone = phone;
	}

	public void showOwner() 
	{
		System.out.println(Owner);
		return;
	}

	public void modifyInformation(String N, String A, String P) 
	{
		name = N;
		address = A;
		phone = P;
		return;
	}

}
