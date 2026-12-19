class Solution {
    public String foreignDictionary(String[] words) {
        if(words.length ==1 )    {
            StringBuilder sb = new StringBuilder();
            Set<Character> set = new HashSet<>();
            for(int i=0; i<words[0].length(); i++) {
                if(set.add(words[0].charAt(i))){
                    sb.append(words[0].charAt(i));
                }
            }
            return sb.toString();
        }
      Map<Character, Set<Character> > outEdges = new HashMap<>();
      Map<Character, Set<Character> > inEdges = new HashMap<>();

      for(int index=1; index<words.length; index++) {
        String first = words[index-1];
        String sec = words[index];
        int i =0;
        int j = 0;
        while(i<first.length() && j<sec.length()) {
            if(first.charAt(i) != sec.charAt(j)){
                outEdges.computeIfAbsent(first.charAt(i), k -> new HashSet<>()).add(sec.charAt(j));
                inEdges.computeIfAbsent(sec.charAt(j), k -> new HashSet<>()).add(first.charAt(i));
                break;
            } else {
                i++;
                j++;
            }
        }
        if(first.length() > sec.length() &&  first.startsWith(sec) ){
            return "";
        }
      }
      //letes find first all included characters
      Set<Character> chars = new HashSet<>();
      for(String word : words) {
        for(int k=0; k<word.length(); k++){
            char c = word.charAt(k);
            chars.add(c);
            if(chars.size()==26){
                break;
            }
        }
        if(chars.size()==26){
                break;
        }
      }

      // now time for implement the topological sort 
      // take element of 0 incoming edges and put it in dq
      ArrayDeque<Character> nodes = new ArrayDeque<>();
      for(char c : chars) {
        if(!inEdges.containsKey(c)){
            nodes.offerLast(c);
        }
      }
      StringBuilder ans = new StringBuilder();
      while(!nodes.isEmpty()){
        char c = nodes.pollFirst();
        ans.append(c);
        chars.remove(c);
        Set<Character> outgoingEdges = outEdges.get(c);
        if(outgoingEdges != null && !outgoingEdges.isEmpty()) {
            for(char ch : outgoingEdges) {
                if(inEdges.containsKey(ch)) {
                    inEdges.get(ch).remove(c);
                    if(inEdges.get(ch).isEmpty()){
                        nodes.offerLast(ch);
                    }
                }
            }
        }
        
      }

      if( !chars.isEmpty()) {
        return "";
      }
      return ans.toString();
    }
}
