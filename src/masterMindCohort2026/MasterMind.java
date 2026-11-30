package masterMindCohort2026;

import java.util.Scanner;

public class MasterMind {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Helper helper = new Helper();

		String[] geheimeCode = helper.maakGeheimeCode();

		String rodePin = "Rood";
		String blauwePin = "Blauw";
		String gelePin = "Geel";
		String groenePin = "Groen";
		String oranjePin = "Oranje";
		String paarsePin = "Paars";

		String zwartePin = "Zwart";
		String wittePin = "Wit";
		String legePin = "Leeg";

		String codeVakje1 = rodePin;
		String codeVakje2 = rodePin;
		String codeVakje3 = blauwePin;
		String codeVakje4 = blauwePin;

		String rij1vakje1 = sc.next();
		String rij1vakje2 = sc.next();
		String rij1vakje3 = sc.next();
		String rij1vakje4 = sc.next();

		if (rij1vakje1.equals(codeVakje1)) {

		} else if (rij1vakje1.equals(codeVakje2)) {

		} else if (rij1vakje1.equals(codeVakje3)) {

		} else if (rij1vakje1.equals(codeVakje4)) {

		} else {

		}
	}
}
