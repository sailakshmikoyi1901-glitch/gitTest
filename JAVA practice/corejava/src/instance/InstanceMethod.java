package instance;

public class InstanceMethod {
	byte b=25;
	public byte gatByteValue() {
		
	return b;
		
	}
	
    public static void main(String[] args) {
    	InstanceMethod obj=new InstanceMethod();
    	byte result=obj.gatByteValue();
    	System.out.println(result);
    }
}
