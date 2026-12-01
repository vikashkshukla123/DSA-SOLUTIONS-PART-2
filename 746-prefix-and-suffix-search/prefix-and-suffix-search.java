class TrieNode{
    int idx;
    TrieNode[]children;


    public TrieNode(){
        idx = -1;
        children = new TrieNode[27];
        for(int i = 0; i < 27; i++){
            children[i] = null;
        }
    }

    void insertIntoTrie(TrieNode root, String s, int currIdx){
        int n = s.length();
        TrieNode curr = root;
        for(int i = 0; i < n; i++){
            int idx_ = s.charAt(i) - 'a';

            if(curr.children[idx_] == null){
                curr.children[idx_] = new TrieNode();
            }
            curr = curr.children[idx_];
            curr.idx = currIdx;
         }
    }
    int search(String toSearch, TrieNode root){
        TrieNode curr = root;
        int ans = 0;
        for(int i = 0; i < toSearch.length(); i++){
            int idx_ = toSearch.charAt(i) - 'a';
            if(curr.children[idx_] == null){
                return -1;
            }

            curr = curr.children[idx_];
        }
        return curr.idx;
    }

}
class WordFilter {
   TrieNode root = new TrieNode();
   TrieNode trieNode = new TrieNode();
    public WordFilter(String[] words) {
        int n = words.length;
        for(int i = 0; i < n; i++){
            String s = words[i];
            StringBuilder sb = new StringBuilder();
            for(int j = s.length() - 1; j >= 0; j--){
                sb.insert(0,s.charAt(j));
                StringBuilder sb1 = new StringBuilder(sb);
                sb1.append("{");
                sb1.append(s);

                trieNode.insertIntoTrie(root,sb1.toString(),i);


            }
        }


        
    }
    
    public int f(String pref, String suff) {
        String toSearch = suff + '{' + pref;
        return trieNode.search(toSearch,root);
        
    }
}

/**
 * Your WordFilter object will be instantiated and called as such:
 * WordFilter obj = new WordFilter(words);
 * int param_1 = obj.f(pref,suff);
 */