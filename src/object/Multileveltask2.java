package object;
class TvRemote{
	public void powerOff() {
		System.out.println("poweroff");
	}
	public void powerOn() {
		System.out.println("poweron");
	}
}
class Smarttv extends TvRemote{
	public void Smarttvmethod(){
		System.out.println("smarttvmethod");
	}
}
class Tv extends Smarttv{
	public void Tvmethod() {
		System.out.println("tvmethod");
	}
}

public class Multileveltask2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tv ob=new Tv();
		ob.powerOff();
		ob.powerOn();
		ob.Smarttvmethod();
		ob.Tvmethod();

	}

}
