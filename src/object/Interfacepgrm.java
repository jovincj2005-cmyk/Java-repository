package object;
interface Bikeacceleration{
	public void bikeacc();
}
interface Bikespeed extends Bikeacceleration{
	public void bikespeed();
}

 class Yamaha implements Bikespeed {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	@Override
	public void bikeacc() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void bikespeed() {
		// TODO Auto-generated method stub
		Yamaha ya=new Yamaha();
		ya.bikeacc();
		ya.bikespeed();
		
	}

}
