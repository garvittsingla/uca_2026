
#include <iostream>
#include "vector"
#include "algorithm"

using namespace std;

long long helper(vector<int>& vec){
    long long answer = 0;
    long long sum = 0;

    sort(vec.begin(),vec.end());

    for(int i = 0 ; i < vec.size() ; i++){
        answer += 1LL * vec[i] * i - sum;
        sum+=vec[i];
    }
    return answer;
}
int main(){
    int m,n;
    cin >> m >> n;

    int maxcolor = 100000;

    vector<vector<int>> rows(maxcolor+1);
    vector<vector<int>> cols(maxcolor+1);

    for(int i = 0 ; i < m ; i++){
        for(int j = 0 ; j < n ; j++){
            int color;
            cin >> color;

            rows[color].push_back(i);
            cols[color].push_back(j);
        }
    }

    long long answer = 0;
    for(int i = 0 ; i < maxcolor+1 ; i++){
        answer += helper(rows[i]);
        answer += helper(cols[i]);
    }

    cout << answer << endl;
    

    
}