class MissMatch{
	public static void main(String[] args){
		int nums[] = {1,2,3,3,5,6};
		int n = nums.length;
		int freq[] = new int[n+1];
		int ans[] = new int[2];
		
		for(int num : nums){
			freq[num]++;
		}
		
		for(int i = 1; i <= n; i++){
			if(freq[i] == 2) ans[0] = i;
			if(freq[i] == 0) ans[1] = i;
		}
		
		for(int a : ans)
			System.out.print(a+" ");
	}
}