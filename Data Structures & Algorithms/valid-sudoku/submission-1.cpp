class Solution {
public:
    bool isValidSudoku(vector<vector<char>>& board) {
        
        for (int i =0; i < 9; i++){
            set<int> row;
            for (int j = 0; j < 9; j++){
                if (board[i][j] == '.') continue;
                if (row.count(board[i][j])){
                    return false;
                }
                row.insert(board[i][j]);
            }
        }
        for (int i =0; i < 9; i++){
            set<int> row;
            for (int j = 0; j < 9; j++){
                if (board[j][i] == '.') continue;
                if (row.count(board[j][i])){
                    return false;
                }
                row.insert(board[j][i]);
            }
        }
        
        map<pair<int,int>, set<char>> mp;

        for (int i =0; i < 9; i++){
            for (int j = 0; j < 9; j++){
                if (board[i][j] == '.') continue;
                if (mp[{i/3, j/3}].count(board[i][j])) return false;
                mp[{i/3, j/3}].insert(board[i][j]);

            }
        }
        return true;
    }
};
