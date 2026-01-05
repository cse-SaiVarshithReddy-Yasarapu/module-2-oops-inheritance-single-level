class JavaApplication {
	public static void execution(){
		System.out.println(Super.a);
		Super.sm();
		System.out.println("SUB CLASS");
		SubClass.sm();
		System.out.println(SubClass.a);
		SubClass sc =new SubClass();
		sc.nsm();


	}
}