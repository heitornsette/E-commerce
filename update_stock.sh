#!/bin/bash

API_URL="https://ecommerce.gsaraiva.com.br/ms-produtos/api/produtos"

echo "Atualizando estoque dos novos produtos (ID 6 a 20)..."

# Atualiza o estoque para os 15 novos produtos
curl -X PATCH "${API_URL}/6/estoque" -H "Content-Type: application/json" -d '{"quantidade": 80}' &
curl -X PATCH "${API_URL}/7/estoque" -H "Content-Type: application/json" -d '{"quantidade": 65}' &
curl -X PATCH "${API_URL}/8/estoque" -H "Content-Type: application/json" -d '{"quantidade": 35}' &
curl -X PATCH "${API_URL}/9/estoque" -H "Content-Type: application/json" -d '{"quantidade": 45}' &
curl -X PATCH "${API_URL}/10/estoque" -H "Content-Type: application/json" -d '{"quantidade": 25}' &
curl -X PATCH "${API_URL}/11/estoque" -H "Content-Type: application/json" -d '{"quantidade": 110}' &
curl -X PATCH "${API_URL}/12/estoque" -H "Content-Type: application/json" -d '{"quantidade": 55}' &
curl -X PATCH "${API_URL}/13/estoque" -H "Content-Type: application/json" -d '{"quantidade": 85}' &
curl -X PATCH "${API_URL}/14/estoque" -H "Content-Type: application/json" -d '{"quantidade": 95}' &
curl -X PATCH "${API_URL}/15/estoque" -H "Content-Type: application/json" -d '{"quantidade": 18}' &
curl -X PATCH "${API_URL}/16/estoque" -H "Content-Type: application/json" -d '{"quantidade": 40}' &
curl -X PATCH "${API_URL}/17/estoque" -H "Content-Type: application/json" -d '{"quantidade": 50}' &
curl -X PATCH "${API_URL}/18/estoque" -H "Content-Type: application/json" -d '{"quantidade": 250}' &
curl -X PATCH "${API_URL}/19/estoque" -H "Content-Type: application/json" -d '{"quantidade": 60}' &
curl -X PATCH "${API_URL}/20/estoque" -H "Content-Type: application/json" -d '{"quantidade": 30}' &

wait
echo -e "\n\nAtualização de estoque concluída para os 15 novos produtos!"
