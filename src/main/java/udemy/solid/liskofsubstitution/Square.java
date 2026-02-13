package udemy.solid.liskofsubstitution;

public class Square implements Shape{
	public int side;
	public Square(int side) {
		this.side=side;
	}
	

	public void setSide(int side) {
		this.side=side;
	}
	public int getLength()
	{
		return this.side;
	}

	@Override
	public int computeArea() {
		return side*side;
	}
}
