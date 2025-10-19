import java.util.*;
class Interview
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		sc.nextLine();
		Set<String>set=new LinkedHashSet<>();
		List<Integer> list= new ArrayList<>();
		for(int i=1;i<=n;i++){
			String pair=sc.nextLine().trim();
			set.add(pair);
			list.add(set.size());
		}
		for(int i: list){
			System.out.println(i);
		}
	}
}
