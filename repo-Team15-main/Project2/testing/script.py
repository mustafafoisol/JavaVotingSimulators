import random
"""
IR
5
Alice (A Party), Bob (B Party), Charlie (C Party), David (D Party), Eve (E Party)
10
1,2,3,4,5
2,1,5,3,4
3,4,1,2,5
4,3,2,5,1
1,5,2,4,3
3,1,4,2,5
5,4,3,1,2
2,3,1,5,4
4,5,3,2,1
1,2,3,5,4
"""
sequence_name=10 #fileName identifier
ballotNum=10000 #number of ballots
skipping_prob=100 # probability of someone not voting for all the people like ,,1,2. Dont change unless needed




testFilePath="/Users/davechi/Desktop/Homework&Book/5801/Proj/repo-Team15/Project1/testing/"
testFilePath+="IR_{}_test.csv".format(sequence_name)

file=open(testFilePath,"w")
file.write("IR\n")
file.write("5"+"\n")
file.write("Alice (A Party), Bob (B Party), Charlie (C Party), David (D Party), Eve (E Party)\n")

file.write(ballotNum.__str__()+"\n")

def parseString(ballot):
    p=""
    for char in ballot:
        if(char==0):
            p+=(",")
        else:
            p+=(char.__str__()+",")
    p=p[:-1]
    return p


allBallot=""
for i in range(ballotNum):
    ballot=[]
    ballot.append(1)
    jud=1
    for i in range(4):
        n1=random.randint(1,skipping_prob)
        if n1> i*2  and jud!=0:  # add missing probability
            ballot.append(i+2)
        else:
            ballot.append(0)
            jud=0
    # print(ballot)
    random.shuffle(ballot)
    ballot=parseString(ballot)
    ballot+="\n"

    allBallot+=(ballot)
file.write(allBallot)