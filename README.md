# jeff-test-Java Code
To Test Java Code in Git CodeSpace

1.檢查目前程式的狀態，礁認有無尚未提交的異動
 $ git status
On branch main
Your branch is up to date with 'origin/main'.

nothing to commit, working tree clean

2.檢查 GitHub 是如有新版本(僅檢查遠端是否有新的程式異動)
 $ git fetch origin
 $ 

 3.比較本機與GitHub的差異
 >> $ git status
 [Your branch is up to date with 'origin/main'.] >> 代表兩邊已同步.

 [XXXXX by 1 commit] >> 代表兩邊不同步.

 4.下載GitHub最新程式到本機端的Codespaces
 >> git pull origin main

 這樣就會把GitHub上的新程式同步(更新Upload)到Codespaces(本機端)

 常用Git指令整理<br>
 指令<tab><tab><tab>                       功能<br>
 git sataus<tab>                 檢查目前狀態<br>
 git fetch origin           檢查GitHub異動<br>
 git log --oneline -5       查看最近5次提交<br>
 git pull origin main       下載並合併最新程式<br>
 git push origin main       上傳本機程式到GitHub<br>
 =====================================================<br>
步驟 1：將修改加入暫存區
>> git add README.md
步驟 2：建立版本紀錄
>> git commit -m "更新 README 說明"

步驟 3：上傳到 GitHub
>> git push origin main

步驟 4：確認結果
>> git status
