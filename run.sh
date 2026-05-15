#!/bin/bash

echo "🧹 Cleaning previous build..."
rm -rf bin

echo "📁 Creating bin directory..."
mkdir -p bin

echo "🔨 Compiling project..."
javac -d bin -sourcepath src $(find src -name "*.java")

if [ $? -eq 0 ]; then
    echo "✅ Compilation Successful!"
    echo "🚀 Launching Fashion E-Commerce Application..."
    echo "============================================"
    java -cp bin com.fashion.ecommerce.main.FashionECommerceApp
else
    echo "❌ Compilation Failed!"
fi
