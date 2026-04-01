package ex01;

import java.awt.Toolkit;

public class BeepTaskTest {

	public static void main(String[] args) throws InterruptedException {
		
		for (int i = 0; i < 5; i++) {
			try {
				System.out.println("탕");
				// throw new InterruptedException("메롱");
				Thread.sleep(500); // 0.5 초 쿨타임
			} catch (InterruptedException e) { // InterruptedException 이러한 에러가 발생하면
				
				e.printStackTrace(); // 이 에러 메시지를 출력
			} 
		}

		Toolkit toolkit = Toolkit.getDefaultToolkit();
		for (int i = 0; i < 5; i++) {
			toolkit.beep();
			Thread.sleep(500);
		}
		
	}

}
