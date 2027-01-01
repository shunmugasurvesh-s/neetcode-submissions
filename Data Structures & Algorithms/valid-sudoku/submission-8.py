class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        L = [{} for _ in range(9)]

        for i in range(0,9):
            d={}
            if(i==0 or i==3 or i==6):
                S={0:{},1:{},2:{}}

            for j in range(0,9):
                if(board[i][j] == "."):
                    continue
                if((board[i][j] in d) or (board[i][j] in L[j])):
                     return False
                elif(j<3):
                    if(board[i][j] in S[0]):
                        return False
                    S[0][board[i][j]] =1
                
                elif(j<6):
                    if(board[i][j] in S[1]):
                        return False
                    S[1][board[i][j]] =1
                
                else:
                    if(board[i][j] in S[2]):
                        return False
                    S[2][board[i][j]] =1

                
                d[board[i][j]] = 1
                L[j][board[i][j]] = 1


        return True
                
