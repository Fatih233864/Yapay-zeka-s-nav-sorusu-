import pandas as pd 
isimler=('sepal length','sepal width','petal length','petal width')
data=pd.read_csv("iris.data",names=isimler)
print(data)   


print (data.head())# ilk 5 eleman 
print (data.head(10))#ilk 10 eleman

print(data.tail())# son 5 eleman 

print(data.tail(7))# son 7 eleman 

print(data.info())# veri seti hakkında genel bilgi
print(data.describe())# veri seti hakkında genel bilgi 


print(data.shape)#veri setinin boyutu ile ilgili genel bilgi
print(data.isnull().sum())# boş verileri  toplamı hakkında bilgi 

print(data['petal length'])# veri setinde petal ve length sütünu yazdır 
print(data.iloc[0,1])#veri setinde 6. satırı yazdır
print(data.iloc[-1]) # veri setinde son satırı yazdır
print(data.iloc[0:20])# veri setinde 0-20 arası sayıları yazdır 
print(data.iloc[0:5,0:2])#  veri setinde 0-5 satır,0-2 arası sütün yazdır


print(data[data['sepal length']>5])# veri setinde  sepal length  sütununda  5 den büyük verileri listele
print("5'den büyük verilerin sayısı:",len(data[data['sepal length']>5]))
