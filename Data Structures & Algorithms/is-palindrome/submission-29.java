class Solution {
	public boolean isPalindrome(String s){

		s = s.replace(" ","");
		s = s.toLowerCase();
        s = s.replaceAll("[^\\p{L}\\p{N}]","");

		StringBuilder reversed = new StringBuilder();

		for(int i = s.length() - 1; i >= 0; i--){
			char letter = s.charAt(i);
			reversed.append(letter);
		}
		
		String reversedString = reversed.toString();
		
		for(int i = 0; i < s.length(); i++){
			if(s.charAt(i) != reversedString.charAt(i)){
				return false;
			}
		}

        return true;
	}
}