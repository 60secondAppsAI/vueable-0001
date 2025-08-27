<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <post-table
            v-if="posts && posts.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:posts="posts"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-posts="getAllPosts"
             >

            </post-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PostTable from "@/components/PostTable";
import PostService from "../services/PostService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PostTable,
  },
  data() {
    return {
      posts: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllPosts(sortBy='postId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PostService.getAllPosts(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.posts.length) {
					this.posts = response.data.posts;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching posts:", error);
        }
        
      } catch (error) {
        console.error("Error fetching post details:", error);
      }
    },
  },
  mounted() {
    this.getAllPosts();
  },
  created() {
    this.$root.$on('searchQueryForPostsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPosts();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPosts('postId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
