package kata5;

public class Main {

	static void main(String[] args) throws Exception {
		Webservice webservice = new Webservice(args[0], args[2], args[3], Integer.parseInt(args[4]), args[4]);
		webservice.start();
	}
}
