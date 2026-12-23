Scanner scan = new Scanner(System.in);
System.out.print("Enter two values");

int i = scan.nextInt();
int j = scan.nextInt();

int min = Math.min(i,j);
System.out.println("min of " + i + " and " + j + " is " + min);
