# GERAR PACOTE
```
mvn clean package
```

# COPIAR ARQUIVO
```
cp /dados/500gb/DadosPessoais/daniel/files/api_jar/print-external-0.0.1-SNAPSHOT.jar \
/var/lib/docker/desenv_api/print-external/
````
# VERIFICAR ARQUIVO
```
ls -lh /var/lib/docker/desenv_api/print-external
```

# RECRIAR IMAGEM

## Remova o container atual
```
docker rm -f print-external
```

## Recrie a imagem
```
cd /var/lib/docker/desenv_api/print-external

docker build -t print-external:1.0 .
```

## Execute novamente usando a rede do host
```
docker run -d \
--name print-external \
--restart unless-stopped \
--network host \
print-external:1.0
```