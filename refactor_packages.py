#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
批量修改Java文件包名脚本
将 cn.bugstack 改为 cn.zhang
"""

import os
import re
import shutil
from pathlib import Path

def find_java_files(root_dir):
    """查找所有Java文件"""
    java_files = []
    for root, dirs, files in os.walk(root_dir):
        for file in files:
            if file.endswith('.java'):
                java_files.append(os.path.join(root, file))
    return java_files

def update_package_in_file(file_path):
    """更新单个文件中的包名"""
    try:
        with open(file_path, 'r', encoding='utf-8') as f:
            content = f.read()
        
        # 替换包声明
        old_content = content
        content = re.sub(r'package cn\.bugstack\.', 'package cn.zhang.', content)
        
        # 替换import语句
        content = re.sub(r'import cn\.bugstack\.', 'import cn.zhang.', content)
        
        # 如果有变化，写回文件
        if content != old_content:
            with open(file_path, 'w', encoding='utf-8') as f:
                f.write(content)
            print(f"已更新: {file_path}")
            return True
        return False
    except Exception as e:
        print(f"处理文件 {file_path} 时出错: {e}")
        return False

def rename_directories(root_dir):
    """重命名目录结构"""
    # 查找所有包含 cn.bugstack 的目录
    bugstack_dirs = []
    for root, dirs, files in os.walk(root_dir):
        if 'cn' in dirs:
            cn_path = os.path.join(root, 'cn')
            if os.path.exists(os.path.join(cn_path, 'bugstack')):
                bugstack_dirs.append(cn_path)
    
    for cn_path in bugstack_dirs:
        bugstack_path = os.path.join(cn_path, 'bugstack')
        zhang_path = os.path.join(cn_path, 'zhang')
        
        if os.path.exists(bugstack_path):
            try:
                # 如果zhang目录已存在，先删除
                if os.path.exists(zhang_path):
                    shutil.rmtree(zhang_path)
                
                # 重命名目录
                shutil.move(bugstack_path, zhang_path)
                print(f"已重命名目录: {bugstack_path} -> {zhang_path}")
            except Exception as e:
                print(f"重命名目录 {bugstack_path} 时出错: {e}")

def main():
    # 获取当前目录
    current_dir = os.getcwd()
    print(f"当前工作目录: {current_dir}")
    
    # 查找所有Java文件
    java_files = find_java_files(current_dir)
    print(f"找到 {len(java_files)} 个Java文件")
    
    # 更新文件内容
    updated_count = 0
    for file_path in java_files:
        if update_package_in_file(file_path):
            updated_count += 1
    
    print(f"更新了 {updated_count} 个文件的内容")
    
    # 重命名目录
    print("\n开始重命名目录...")
    rename_directories(current_dir)
    
    print("\n包名重构完成！")
    print("请检查以下内容:")
    print("1. 所有Java文件的包名已从 cn.bugstack 改为 cn.zhang")
    print("2. 目录结构已从 cn/bugstack 改为 cn/zhang")
    print("3. 请重新编译项目以确保所有引用都正确更新")

if __name__ == "__main__":
    main()
