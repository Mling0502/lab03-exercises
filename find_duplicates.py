def find_duplicates_nested_loop(l: list) -> list:
    # Replace "return None" with your code
    return_list = []
    for i in range(len(l)):
        for j in range(len(l)):
            if i != j:
                if l[i] == l[j]:
                    if l[i] not in return_list:
                        return_list.append(l[i])
                
    return return_list

# In Python, if __name__ == "__main__" is a conditional check that determines whether 
# a Python file is being run as the main program or imported as a module into another 
# script.
def find_dupes_hash(my_list: list) -> list:
    sh = set()
    return_list = set()
    for i in range(len(my_list)):
        if my_list[i] in sh and my_list[i] not in return_list:
            return_list.add(my_list[i])
        else:
            sh.add(my_list[i])

            
        

    return return_list
    



if __name__ == "__main__":
    sample1 = [3, 7, 5, 6, 7, 4, 8, 5, 7, 66]
    sample2 = [3, 5, 6, 4, 4, 5, 66, 6, 7, 6]
    sample3 = [3, 0, 5, 1, 0]
    sample4 = [3]
    
    print("Sample 1:", find_duplicates_nested_loop(sample1))
    print("Sample 2:", find_duplicates_nested_loop(sample2))
    print("Sample 3:", find_duplicates_nested_loop(sample3))
    print("Sample 4:", find_duplicates_nested_loop(sample4))
    print("Sample 1:", find_dupes_hash(sample1))
    print("Sample 2:", find_dupes_hash(sample2))
    print("Sample 3:", find_dupes_hash(sample3))
    print("Sample 4:", find_dupes_hash(sample4))