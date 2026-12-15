class Solution {
    int n;
    vector<vector<string>> rets;
    unordered_map<string, vector<string>> Map;
public:
    vector<vector<string>> wordSquares(vector<string>& words) {
        this->n = words[0].size();
        for(auto & word: words){
            for(int ii=0; ii<word.size(); ++ii){
                Map[word.substr(0, ii)].push_back(word);
            }
        }
        vector<string>square;
        dfs(0, square, words);
        return rets;
    }

    void dfs(int row, vector<string> & square, vector<string> & words){
        if(row == n){
            rets.push_back(square);
            return;
        }
        string prefix;
        for(int ii=0; ii<row; ++ii){
            prefix.push_back(square[ii][row]);
        }
        for(auto& word: Map[prefix]){
            square.push_back(word);
            dfs(row+1, square, words);
            square.pop_back();
        }
    }
};