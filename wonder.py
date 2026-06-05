def wonder(number) -> list :
    list = [1,1,1]
    if number <= 2 :
        return list[:number + 1]
    else :
        for i in range (3, number + 1):
            list.append(list[i-2] + list[i-3])
        return list     

if __name__ == '__main__':
    pass