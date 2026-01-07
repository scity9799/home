package homework1;

import java.util.Scanner;

//한 곡당 가격은 200원, 음료 가격은 100원이다.
//사용자로부터 금액을 입력받아 음료를 구매하지 않을 경우 부를 수 있는 곡 수와 잔돈 출력하기
//음료를 구매할 경우 부를 수 있는 곡 수와 잔돈 출력하기
//[입력 예시]
//금액입력 : 1000
//
//[출력 예시]
//5곡을 부를 수 있으며 잔돈은 0원입니다
//음료를 마시고 싶으면 4곡을 부를 수 있으며 잔돈은 100원입니다

public class Ex1 {//클래스 시작
	public static void main(String[] args) {//main 메소드 시작
		//입력클래스 import
		Scanner sc = new Scanner(System.in);
		//한곡가격, 음료가격 상수선언
		final int SONG = 200, DRINK = 100;
		//입력메세지 출력
		System.out.println("금액입력 : ");
		//정수형 금액 입력
		int money = sc.nextInt();
		//입력메세지 출력
		System.out.println("음료개수 : ");
		//정수형 가격 출력
		int dNum = sc.nextInt();
		//음료를 먹냐 안먹냐를 개수로 파악함
		//0개보다 작거나같으면 안먹는거고 크면 먹는거로 생각
		if(dNum<=0) {//if문 시작
			//printf를 이용해 출력
			System.out.printf("%d곡을 부를 수 있으며 잔돈은 %d원입니다", 
					(money / SONG), (money % SONG));
		}//if문 끝 
		else {//else문 시작
			//printf를 이용해 출력
			System.out.printf("음료를 마시고 싶으면 %d곡을 부를 수 있으며 잔돈은 %d원입니다", 
					((money-DRINK*dNum)/SONG),(money-DRINK*dNum)%SONG);
		}//else문 끝
		//스캐너 닫기
		sc.close();
	}//main 메소드 끝
}//클래스 끝
