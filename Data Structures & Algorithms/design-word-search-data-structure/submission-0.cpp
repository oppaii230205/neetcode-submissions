class WordDictionary {
private:
    unordered_set<string> words; 

public:
    WordDictionary() {
    
    }
    
    void addWord(string word) {
        words.insert(word);
    }
    
    bool search(string word) {
        return check(word);
    }

    bool check(string& word) {
        if (words.contains(word))
            return true;

        int index = word.find('.');
        if (index != -1) {
            for (int i = 0; i < 26; ++i) {
                word[index] = static_cast<char>((int)'a' + i);
                bool temp = search(word);
                word[index] = '.';
                if (temp) {
                    return true;
                }
            }
        }

        return false;
    }
};

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary* obj = new WordDictionary();
 * obj->addWord(word);
 * bool param_2 = obj->search(word);
 */